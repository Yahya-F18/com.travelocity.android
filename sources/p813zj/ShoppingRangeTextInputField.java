package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsBasicLocalizedText;
import ie.EgdsInputValidation;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingRangeTextInputField.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001:\t*?(C.%\u0019,1Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0096\u0001\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u0015HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b*\u00100R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b,\u00104\u001a\u0004\b(\u00105R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b)\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b.\u0010;R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b7\u0010<\u001a\u0004\b%\u0010=R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b>\u0010&\u001a\u0004\b?\u0010\u001cR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010&\u001a\u0004\b>\u0010\u001cR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b9\u0010B¨\u0006D"}, m122960d2 = {"Lzj/v6;", "Lma/m0;", "", "__typename", "numberFormat", "Lzj/v6$f;", "minValueInput", "Lzj/v6$c;", "maxValueInput", "Lzj/v6$e;", "minValueAnalytics", "Lzj/v6$b;", "maxValueAnalytics", "Lzj/v6$g;", "shoppingTextInputRange", "Lzj/v6$d;", "minValueAccessibility", "Lzj/v6$a;", "maxValueAccessibility", "lowerBoundAccessibility", "upperBoundAccessibility", "Lzj/d9;", "shoppingSortAndFilterCommonFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lzj/v6$f;Lzj/v6$c;Lzj/v6$e;Lzj/v6$b;Lzj/v6$g;Lzj/v6$d;Lzj/v6$a;Ljava/lang/String;Ljava/lang/String;Lzj/d9;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lzj/v6$f;Lzj/v6$c;Lzj/v6$e;Lzj/v6$b;Lzj/v6$g;Lzj/v6$d;Lzj/v6$a;Ljava/lang/String;Ljava/lang/String;Lzj/d9;)Lzj/v6;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "j", PhoneLaunchActivity.TAG, "Lzj/v6$f;", "i", "()Lzj/v6$f;", "g", "Lzj/v6$c;", "()Lzj/v6$c;", "h", "Lzj/v6$e;", "()Lzj/v6$e;", "Lzj/v6$b;", "()Lzj/v6$b;", "Lzj/v6$g;", "l", "()Lzj/v6$g;", "k", "Lzj/v6$d;", "()Lzj/v6$d;", "Lzj/v6$a;", "()Lzj/v6$a;", "m", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "o", "Lzj/d9;", "()Lzj/d9;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.v6, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ShoppingRangeTextInputField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String numberFormat;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final MinValueInput minValueInput;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final MaxValueInput maxValueInput;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final MinValueAnalytics minValueAnalytics;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final MaxValueAnalytics maxValueAnalytics;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingTextInputRange shoppingTextInputRange;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final MinValueAccessibility minValueAccessibility;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final MaxValueAccessibility maxValueAccessibility;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final String lowerBoundAccessibility;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String upperBoundAccessibility;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields;

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$a;", "", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z;", "()Lge/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$a, reason: from toString */
    public static final /* data */ class MaxValueAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicLocalizedText egdsBasicLocalizedText;

        public MaxValueAccessibility(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
            return this.egdsBasicLocalizedText;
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
            if (!(other instanceof MaxValueAccessibility)) {
                return false;
            }
            MaxValueAccessibility maxValueAccessibility = (MaxValueAccessibility) other;
            return Intrinsics.m123810e(this.__typename, maxValueAccessibility.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, maxValueAccessibility.egdsBasicLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
            return iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "MaxValueAccessibility(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$b, reason: from toString */
    public static final /* data */ class MaxValueAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public MaxValueAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof MaxValueAnalytics)) {
                return false;
            }
            MaxValueAnalytics maxValueAnalytics = (MaxValueAnalytics) other;
            return Intrinsics.m123810e(this.__typename, maxValueAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, maxValueAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MaxValueAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lzj/v6$c;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "Lzj/v6$h;", "validations", "value", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "d", "Z", "()Z", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$c, reason: from toString */
    public static final /* data */ class MaxValueInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Validation1> validations;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String value;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean readOnly;

        public MaxValueInput(@NotNull String label, List<Validation1> list, String str, boolean z14) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.validations = list;
            this.value = str;
            this.readOnly = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
        }

        /* renamed from: c */
        public final List<Validation1> m276201c() {
            return this.validations;
        }

        /* renamed from: d, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MaxValueInput)) {
                return false;
            }
            MaxValueInput maxValueInput = (MaxValueInput) other;
            return Intrinsics.m123810e(this.label, maxValueInput.label) && Intrinsics.m123810e(this.validations, maxValueInput.validations) && Intrinsics.m123810e(this.value, maxValueInput.value) && this.readOnly == maxValueInput.readOnly;
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            List<Validation1> list = this.validations;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.value;
            return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.readOnly);
        }

        @NotNull
        public String toString() {
            return "MaxValueInput(label=" + this.label + ", validations=" + this.validations + ", value=" + this.value + ", readOnly=" + this.readOnly + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$d;", "", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z;", "()Lge/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$d, reason: from toString */
    public static final /* data */ class MinValueAccessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicLocalizedText egdsBasicLocalizedText;

        public MinValueAccessibility(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
            return this.egdsBasicLocalizedText;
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
            if (!(other instanceof MinValueAccessibility)) {
                return false;
            }
            MinValueAccessibility minValueAccessibility = (MinValueAccessibility) other;
            return Intrinsics.m123810e(this.__typename, minValueAccessibility.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, minValueAccessibility.egdsBasicLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
            return iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "MinValueAccessibility(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$e;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$e, reason: from toString */
    public static final /* data */ class MinValueAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public MinValueAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof MinValueAnalytics)) {
                return false;
            }
            MinValueAnalytics minValueAnalytics = (MinValueAnalytics) other;
            return Intrinsics.m123810e(this.__typename, minValueAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, minValueAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MinValueAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lzj/v6$f;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "Lzj/v6$i;", "validations", "value", "", "readOnly", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "d", "Z", "()Z", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$f, reason: from toString */
    public static final /* data */ class MinValueInput {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String label;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Validation> validations;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String value;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean readOnly;

        public MinValueInput(@NotNull String label, List<Validation> list, String str, boolean z14) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.label = label;
            this.validations = list;
            this.value = str;
            this.readOnly = z14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getReadOnly() {
            return this.readOnly;
        }

        /* renamed from: c */
        public final List<Validation> m276209c() {
            return this.validations;
        }

        /* renamed from: d, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MinValueInput)) {
                return false;
            }
            MinValueInput minValueInput = (MinValueInput) other;
            return Intrinsics.m123810e(this.label, minValueInput.label) && Intrinsics.m123810e(this.validations, minValueInput.validations) && Intrinsics.m123810e(this.value, minValueInput.value) && this.readOnly == minValueInput.readOnly;
        }

        public int hashCode() {
            int iHashCode = this.label.hashCode() * 31;
            List<Validation> list = this.validations;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.value;
            return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.readOnly);
        }

        @NotNull
        public String toString() {
            return "MinValueInput(label=" + this.label + ", validations=" + this.validations + ", value=" + this.value + ", readOnly=" + this.readOnly + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lzj/v6$g;", "", "", "__typename", "Lzj/o6;", "shoppingRangeTextFilterOption", "<init>", "(Ljava/lang/String;Lzj/o6;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lzj/o6;)Lzj/v6$g;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lzj/o6;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lzj/o6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$g, reason: from toString */
    public static final /* data */ class ShoppingTextInputRange {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingRangeTextFilterOption shoppingRangeTextFilterOption;

        public ShoppingTextInputRange(@NotNull String __typename, @NotNull ShoppingRangeTextFilterOption shoppingRangeTextFilterOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingRangeTextFilterOption, "shoppingRangeTextFilterOption");
            this.__typename = __typename;
            this.shoppingRangeTextFilterOption = shoppingRangeTextFilterOption;
        }

        /* renamed from: b */
        public static /* synthetic */ ShoppingTextInputRange m276211b(ShoppingTextInputRange shoppingTextInputRange, String str, ShoppingRangeTextFilterOption shoppingRangeTextFilterOption, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = shoppingTextInputRange.__typename;
            }
            if ((i14 & 2) != 0) {
                shoppingRangeTextFilterOption = shoppingTextInputRange.shoppingRangeTextFilterOption;
            }
            return shoppingTextInputRange.m276212a(str, shoppingRangeTextFilterOption);
        }

        @NotNull
        /* renamed from: a */
        public final ShoppingTextInputRange m276212a(@NotNull String __typename, @NotNull ShoppingRangeTextFilterOption shoppingRangeTextFilterOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingRangeTextFilterOption, "shoppingRangeTextFilterOption");
            return new ShoppingTextInputRange(__typename, shoppingRangeTextFilterOption);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final ShoppingRangeTextFilterOption getShoppingRangeTextFilterOption() {
            return this.shoppingRangeTextFilterOption;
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
            if (!(other instanceof ShoppingTextInputRange)) {
                return false;
            }
            ShoppingTextInputRange shoppingTextInputRange = (ShoppingTextInputRange) other;
            return Intrinsics.m123810e(this.__typename, shoppingTextInputRange.__typename) && Intrinsics.m123810e(this.shoppingRangeTextFilterOption, shoppingTextInputRange.shoppingRangeTextFilterOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingRangeTextFilterOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingTextInputRange(__typename=" + this.__typename + ", shoppingRangeTextFilterOption=" + this.shoppingRangeTextFilterOption + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$h;", "", "", "__typename", "Lie/g;", "egdsInputValidation", "<init>", "(Ljava/lang/String;Lie/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/g;", "()Lie/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$h, reason: from toString */
    public static final /* data */ class Validation1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInputValidation egdsInputValidation;

        public Validation1(@NotNull String __typename, @NotNull EgdsInputValidation egdsInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInputValidation, "egdsInputValidation");
            this.__typename = __typename;
            this.egdsInputValidation = egdsInputValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInputValidation getEgdsInputValidation() {
            return this.egdsInputValidation;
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
            if (!(other instanceof Validation1)) {
                return false;
            }
            Validation1 validation1 = (Validation1) other;
            return Intrinsics.m123810e(this.__typename, validation1.__typename) && Intrinsics.m123810e(this.egdsInputValidation, validation1.egdsInputValidation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInputValidation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation1(__typename=" + this.__typename + ", egdsInputValidation=" + this.egdsInputValidation + ")";
        }
    }

    /* compiled from: ShoppingRangeTextInputField.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzj/v6$i;", "", "", "__typename", "Lie/g;", "egdsInputValidation", "<init>", "(Ljava/lang/String;Lie/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lie/g;", "()Lie/g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.v6$i, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsInputValidation egdsInputValidation;

        public Validation(@NotNull String __typename, @NotNull EgdsInputValidation egdsInputValidation) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsInputValidation, "egdsInputValidation");
            this.__typename = __typename;
            this.egdsInputValidation = egdsInputValidation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsInputValidation getEgdsInputValidation() {
            return this.egdsInputValidation;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.egdsInputValidation, validation.egdsInputValidation);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsInputValidation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", egdsInputValidation=" + this.egdsInputValidation + ")";
        }
    }

    public ShoppingRangeTextInputField(@NotNull String __typename, String str, @NotNull MinValueInput minValueInput, @NotNull MaxValueInput maxValueInput, MinValueAnalytics minValueAnalytics, MaxValueAnalytics maxValueAnalytics, @NotNull ShoppingTextInputRange shoppingTextInputRange, MinValueAccessibility minValueAccessibility, MaxValueAccessibility maxValueAccessibility, String str2, String str3, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(minValueInput, "minValueInput");
        Intrinsics.checkNotNullParameter(maxValueInput, "maxValueInput");
        Intrinsics.checkNotNullParameter(shoppingTextInputRange, "shoppingTextInputRange");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        this.__typename = __typename;
        this.numberFormat = str;
        this.minValueInput = minValueInput;
        this.maxValueInput = maxValueInput;
        this.minValueAnalytics = minValueAnalytics;
        this.maxValueAnalytics = maxValueAnalytics;
        this.shoppingTextInputRange = shoppingTextInputRange;
        this.minValueAccessibility = minValueAccessibility;
        this.maxValueAccessibility = maxValueAccessibility;
        this.lowerBoundAccessibility = str2;
        this.upperBoundAccessibility = str3;
        this.shoppingSortAndFilterCommonFields = shoppingSortAndFilterCommonFields;
    }

    /* renamed from: b */
    public static /* synthetic */ ShoppingRangeTextInputField m276181b(ShoppingRangeTextInputField shoppingRangeTextInputField, String str, String str2, MinValueInput minValueInput, MaxValueInput maxValueInput, MinValueAnalytics minValueAnalytics, MaxValueAnalytics maxValueAnalytics, ShoppingTextInputRange shoppingTextInputRange, MinValueAccessibility minValueAccessibility, MaxValueAccessibility maxValueAccessibility, String str3, String str4, ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingRangeTextInputField.__typename;
        }
        if ((i14 & 2) != 0) {
            str2 = shoppingRangeTextInputField.numberFormat;
        }
        if ((i14 & 4) != 0) {
            minValueInput = shoppingRangeTextInputField.minValueInput;
        }
        if ((i14 & 8) != 0) {
            maxValueInput = shoppingRangeTextInputField.maxValueInput;
        }
        if ((i14 & 16) != 0) {
            minValueAnalytics = shoppingRangeTextInputField.minValueAnalytics;
        }
        if ((i14 & 32) != 0) {
            maxValueAnalytics = shoppingRangeTextInputField.maxValueAnalytics;
        }
        if ((i14 & 64) != 0) {
            shoppingTextInputRange = shoppingRangeTextInputField.shoppingTextInputRange;
        }
        if ((i14 & 128) != 0) {
            minValueAccessibility = shoppingRangeTextInputField.minValueAccessibility;
        }
        if ((i14 & 256) != 0) {
            maxValueAccessibility = shoppingRangeTextInputField.maxValueAccessibility;
        }
        if ((i14 & 512) != 0) {
            str3 = shoppingRangeTextInputField.lowerBoundAccessibility;
        }
        if ((i14 & 1024) != 0) {
            str4 = shoppingRangeTextInputField.upperBoundAccessibility;
        }
        if ((i14 & 2048) != 0) {
            shoppingSortAndFilterCommonFields = shoppingRangeTextInputField.shoppingSortAndFilterCommonFields;
        }
        String str5 = str4;
        ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields2 = shoppingSortAndFilterCommonFields;
        MaxValueAccessibility maxValueAccessibility2 = maxValueAccessibility;
        String str6 = str3;
        ShoppingTextInputRange shoppingTextInputRange2 = shoppingTextInputRange;
        MinValueAccessibility minValueAccessibility2 = minValueAccessibility;
        MinValueAnalytics minValueAnalytics2 = minValueAnalytics;
        MaxValueAnalytics maxValueAnalytics2 = maxValueAnalytics;
        return shoppingRangeTextInputField.m276182a(str, str2, minValueInput, maxValueInput, minValueAnalytics2, maxValueAnalytics2, shoppingTextInputRange2, minValueAccessibility2, maxValueAccessibility2, str6, str5, shoppingSortAndFilterCommonFields2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingRangeTextInputField m276182a(@NotNull String __typename, String numberFormat, @NotNull MinValueInput minValueInput, @NotNull MaxValueInput maxValueInput, MinValueAnalytics minValueAnalytics, MaxValueAnalytics maxValueAnalytics, @NotNull ShoppingTextInputRange shoppingTextInputRange, MinValueAccessibility minValueAccessibility, MaxValueAccessibility maxValueAccessibility, String lowerBoundAccessibility, String upperBoundAccessibility, @NotNull ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFields) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(minValueInput, "minValueInput");
        Intrinsics.checkNotNullParameter(maxValueInput, "maxValueInput");
        Intrinsics.checkNotNullParameter(shoppingTextInputRange, "shoppingTextInputRange");
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterCommonFields, "shoppingSortAndFilterCommonFields");
        return new ShoppingRangeTextInputField(__typename, numberFormat, minValueInput, maxValueInput, minValueAnalytics, maxValueAnalytics, shoppingTextInputRange, minValueAccessibility, maxValueAccessibility, lowerBoundAccessibility, upperBoundAccessibility, shoppingSortAndFilterCommonFields);
    }

    /* renamed from: c, reason: from getter */
    public final String getLowerBoundAccessibility() {
        return this.lowerBoundAccessibility;
    }

    /* renamed from: d, reason: from getter */
    public final MaxValueAccessibility getMaxValueAccessibility() {
        return this.maxValueAccessibility;
    }

    /* renamed from: e, reason: from getter */
    public final MaxValueAnalytics getMaxValueAnalytics() {
        return this.maxValueAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingRangeTextInputField)) {
            return false;
        }
        ShoppingRangeTextInputField shoppingRangeTextInputField = (ShoppingRangeTextInputField) other;
        return Intrinsics.m123810e(this.__typename, shoppingRangeTextInputField.__typename) && Intrinsics.m123810e(this.numberFormat, shoppingRangeTextInputField.numberFormat) && Intrinsics.m123810e(this.minValueInput, shoppingRangeTextInputField.minValueInput) && Intrinsics.m123810e(this.maxValueInput, shoppingRangeTextInputField.maxValueInput) && Intrinsics.m123810e(this.minValueAnalytics, shoppingRangeTextInputField.minValueAnalytics) && Intrinsics.m123810e(this.maxValueAnalytics, shoppingRangeTextInputField.maxValueAnalytics) && Intrinsics.m123810e(this.shoppingTextInputRange, shoppingRangeTextInputField.shoppingTextInputRange) && Intrinsics.m123810e(this.minValueAccessibility, shoppingRangeTextInputField.minValueAccessibility) && Intrinsics.m123810e(this.maxValueAccessibility, shoppingRangeTextInputField.maxValueAccessibility) && Intrinsics.m123810e(this.lowerBoundAccessibility, shoppingRangeTextInputField.lowerBoundAccessibility) && Intrinsics.m123810e(this.upperBoundAccessibility, shoppingRangeTextInputField.upperBoundAccessibility) && Intrinsics.m123810e(this.shoppingSortAndFilterCommonFields, shoppingRangeTextInputField.shoppingSortAndFilterCommonFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final MaxValueInput getMaxValueInput() {
        return this.maxValueInput;
    }

    /* renamed from: g, reason: from getter */
    public final MinValueAccessibility getMinValueAccessibility() {
        return this.minValueAccessibility;
    }

    /* renamed from: h, reason: from getter */
    public final MinValueAnalytics getMinValueAnalytics() {
        return this.minValueAnalytics;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.numberFormat;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.minValueInput.hashCode()) * 31) + this.maxValueInput.hashCode()) * 31;
        MinValueAnalytics minValueAnalytics = this.minValueAnalytics;
        int iHashCode3 = (iHashCode2 + (minValueAnalytics == null ? 0 : minValueAnalytics.hashCode())) * 31;
        MaxValueAnalytics maxValueAnalytics = this.maxValueAnalytics;
        int iHashCode4 = (((iHashCode3 + (maxValueAnalytics == null ? 0 : maxValueAnalytics.hashCode())) * 31) + this.shoppingTextInputRange.hashCode()) * 31;
        MinValueAccessibility minValueAccessibility = this.minValueAccessibility;
        int iHashCode5 = (iHashCode4 + (minValueAccessibility == null ? 0 : minValueAccessibility.hashCode())) * 31;
        MaxValueAccessibility maxValueAccessibility = this.maxValueAccessibility;
        int iHashCode6 = (iHashCode5 + (maxValueAccessibility == null ? 0 : maxValueAccessibility.hashCode())) * 31;
        String str2 = this.lowerBoundAccessibility;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.upperBoundAccessibility;
        return ((iHashCode7 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.shoppingSortAndFilterCommonFields.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final MinValueInput getMinValueInput() {
        return this.minValueInput;
    }

    /* renamed from: j, reason: from getter */
    public final String getNumberFormat() {
        return this.numberFormat;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final ShoppingSortAndFilterCommonFields getShoppingSortAndFilterCommonFields() {
        return this.shoppingSortAndFilterCommonFields;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final ShoppingTextInputRange getShoppingTextInputRange() {
        return this.shoppingTextInputRange;
    }

    /* renamed from: m, reason: from getter */
    public final String getUpperBoundAccessibility() {
        return this.upperBoundAccessibility;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "ShoppingRangeTextInputField(__typename=" + this.__typename + ", numberFormat=" + this.numberFormat + ", minValueInput=" + this.minValueInput + ", maxValueInput=" + this.maxValueInput + ", minValueAnalytics=" + this.minValueAnalytics + ", maxValueAnalytics=" + this.maxValueAnalytics + ", shoppingTextInputRange=" + this.shoppingTextInputRange + ", minValueAccessibility=" + this.minValueAccessibility + ", maxValueAccessibility=" + this.maxValueAccessibility + ", lowerBoundAccessibility=" + this.lowerBoundAccessibility + ", upperBoundAccessibility=" + this.upperBoundAccessibility + ", shoppingSortAndFilterCommonFields=" + this.shoppingSortAndFilterCommonFields + ")";
    }
}
