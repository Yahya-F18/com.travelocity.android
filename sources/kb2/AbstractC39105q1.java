package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: TripsSaveItemViewData.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0006\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lkb2/q1;", "", "Lxb3/a;", C20314k.a.f69536h, "<init>", "(Lxb3/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxb3/a;", "()Lxb3/a;", "b", "Lkb2/q1$a;", "Lkb2/q1$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.q1 */
/* loaded from: classes19.dex */
public abstract class AbstractC39105q1 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGDSButtonAttributes attributes;

    public /* synthetic */ AbstractC39105q1(EGDSButtonAttributes eGDSButtonAttributes, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSButtonAttributes);
    }

    @NotNull
    /* renamed from: a */
    public abstract EGDSButtonAttributes getAttributes();

    public AbstractC39105q1(EGDSButtonAttributes eGDSButtonAttributes) {
        this.attributes = eGDSButtonAttributes;
    }

    /* compiled from: TripsSaveItemViewData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lkb2/q1$a;", "Lkb2/q1;", "", PillElement.JSON_PROPERTY_LABEL, "Lxb3/a;", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Lxb3/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxb3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxb3/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.q1$a, reason: from toString */
    public static final /* data */ class PrimaryButton extends AbstractC39105q1 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSButtonAttributes attributes;

        public /* synthetic */ PrimaryButton(String str, EGDSButtonAttributes eGDSButtonAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            String str2;
            if ((i14 & 2) != 0) {
                str2 = str;
                eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, str2, false, false, false, null, 122, null);
            } else {
                str2 = str;
            }
            this(str2, eGDSButtonAttributes);
        }

        @Override // kb2.AbstractC39105q1
        @NotNull
        /* renamed from: a, reason: from getter */
        public EGDSButtonAttributes getAttributes() {
            return this.attributes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimaryButton)) {
                return false;
            }
            PrimaryButton primaryButton = (PrimaryButton) other;
            return Intrinsics.m123810e(this.label, primaryButton.label) && Intrinsics.m123810e(this.attributes, primaryButton.attributes);
        }

        public int hashCode() {
            String str = this.label;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.attributes.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryButton(label=" + this.label + ", attributes=" + this.attributes + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrimaryButton(String str, @NotNull EGDSButtonAttributes attributes) {
            super(attributes, null);
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.label = str;
            this.attributes = attributes;
        }
    }

    /* compiled from: TripsSaveItemViewData.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lkb2/q1$b;", "Lkb2/q1;", "", PillElement.JSON_PROPERTY_LABEL, "Lxb3/a;", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Lxb3/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Ljava/lang/String;", "getLabel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxb3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxb3/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.q1$b, reason: from toString */
    public static final /* data */ class SecondaryButton extends AbstractC39105q1 {

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String label;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSButtonAttributes attributes;

        public /* synthetic */ SecondaryButton(String str, EGDSButtonAttributes eGDSButtonAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            String str2;
            if ((i14 & 2) != 0) {
                str2 = str;
                eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340254h), null, str2, false, false, false, null, 122, null);
            } else {
                str2 = str;
            }
            this(str2, eGDSButtonAttributes);
        }

        @Override // kb2.AbstractC39105q1
        @NotNull
        /* renamed from: a, reason: from getter */
        public EGDSButtonAttributes getAttributes() {
            return this.attributes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondaryButton)) {
                return false;
            }
            SecondaryButton secondaryButton = (SecondaryButton) other;
            return Intrinsics.m123810e(this.label, secondaryButton.label) && Intrinsics.m123810e(this.attributes, secondaryButton.attributes);
        }

        public int hashCode() {
            String str = this.label;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.attributes.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryButton(label=" + this.label + ", attributes=" + this.attributes + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SecondaryButton(String str, @NotNull EGDSButtonAttributes attributes) {
            super(attributes, null);
            Intrinsics.checkNotNullParameter(attributes, "attributes");
            this.label = str;
            this.attributes = attributes;
        }
    }
}
