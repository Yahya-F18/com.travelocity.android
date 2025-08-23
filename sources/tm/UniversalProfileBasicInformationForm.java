package tm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileBasicInformationForm.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0013B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ltm/g2;", "Lma/m0;", "Ltm/g2$a;", "basicInformation", "<init>", "(Ltm/g2$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltm/g2$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltm/g2$a;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tm.g2, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class UniversalProfileBasicInformationForm implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final BasicInformation basicInformation;

    /* compiled from: UniversalProfileBasicInformationForm.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltm/g2$a;", "", "", "__typename", "Ltm/q8;", "universalProfileInformationBasicForm", "<init>", "(Ljava/lang/String;Ltm/q8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltm/q8;", "()Ltm/q8;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tm.g2$a, reason: from toString */
    public static final /* data */ class BasicInformation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UniversalProfileInformationBasicForm universalProfileInformationBasicForm;

        public BasicInformation(@NotNull String __typename, @NotNull UniversalProfileInformationBasicForm universalProfileInformationBasicForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(universalProfileInformationBasicForm, "universalProfileInformationBasicForm");
            this.__typename = __typename;
            this.universalProfileInformationBasicForm = universalProfileInformationBasicForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UniversalProfileInformationBasicForm getUniversalProfileInformationBasicForm() {
            return this.universalProfileInformationBasicForm;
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
            if (!(other instanceof BasicInformation)) {
                return false;
            }
            BasicInformation basicInformation = (BasicInformation) other;
            return Intrinsics.m123810e(this.__typename, basicInformation.__typename) && Intrinsics.m123810e(this.universalProfileInformationBasicForm, basicInformation.universalProfileInformationBasicForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.universalProfileInformationBasicForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "BasicInformation(__typename=" + this.__typename + ", universalProfileInformationBasicForm=" + this.universalProfileInformationBasicForm + ")";
        }
    }

    public UniversalProfileBasicInformationForm(@NotNull BasicInformation basicInformation) {
        Intrinsics.checkNotNullParameter(basicInformation, "basicInformation");
        this.basicInformation = basicInformation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BasicInformation getBasicInformation() {
        return this.basicInformation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UniversalProfileBasicInformationForm) && Intrinsics.m123810e(this.basicInformation, ((UniversalProfileBasicInformationForm) other).basicInformation);
    }

    public int hashCode() {
        return this.basicInformation.hashCode();
    }

    @NotNull
    public String toString() {
        return "UniversalProfileBasicInformationForm(basicInformation=" + this.basicInformation + ")";
    }
}
