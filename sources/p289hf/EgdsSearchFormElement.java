package p289hf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p240ff.EgdsInputField;

/* compiled from: EgdsSearchFormElement.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Lhf/l;", "Lma/m0;", "", "__typename", "Lge/r2;", "egdsElement", "Lff/i;", "egdsInputField", "Lhf/n;", "egdsSearchFormField", "<init>", "(Ljava/lang/String;Lge/r2;Lff/i;Lhf/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lge/r2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/r2;", PhoneLaunchActivity.TAG, "Lff/i;", "b", "()Lff/i;", "g", "Lhf/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lhf/n;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hf.l, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class EgdsSearchFormElement implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final EgdsElement egdsElement;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EgdsInputField egdsInputField;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EgdsSearchFormField egdsSearchFormField;

    public EgdsSearchFormElement(@NotNull String __typename, EgdsElement egdsElement, EgdsInputField egdsInputField, EgdsSearchFormField egdsSearchFormField) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.egdsElement = egdsElement;
        this.egdsInputField = egdsInputField;
        this.egdsSearchFormField = egdsSearchFormField;
    }

    /* renamed from: a, reason: from getter */
    public final EgdsElement getEgdsElement() {
        return this.egdsElement;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsInputField getEgdsInputField() {
        return this.egdsInputField;
    }

    /* renamed from: c, reason: from getter */
    public final EgdsSearchFormField getEgdsSearchFormField() {
        return this.egdsSearchFormField;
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
        if (!(other instanceof EgdsSearchFormElement)) {
            return false;
        }
        EgdsSearchFormElement egdsSearchFormElement = (EgdsSearchFormElement) other;
        return Intrinsics.m123810e(this.__typename, egdsSearchFormElement.__typename) && Intrinsics.m123810e(this.egdsElement, egdsSearchFormElement.egdsElement) && Intrinsics.m123810e(this.egdsInputField, egdsSearchFormElement.egdsInputField) && Intrinsics.m123810e(this.egdsSearchFormField, egdsSearchFormElement.egdsSearchFormField);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        EgdsElement egdsElement = this.egdsElement;
        int iHashCode2 = (iHashCode + (egdsElement == null ? 0 : egdsElement.hashCode())) * 31;
        EgdsInputField egdsInputField = this.egdsInputField;
        int iHashCode3 = (iHashCode2 + (egdsInputField == null ? 0 : egdsInputField.hashCode())) * 31;
        EgdsSearchFormField egdsSearchFormField = this.egdsSearchFormField;
        return iHashCode3 + (egdsSearchFormField != null ? egdsSearchFormField.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EgdsSearchFormElement(__typename=" + this.__typename + ", egdsElement=" + this.egdsElement + ", egdsInputField=" + this.egdsInputField + ", egdsSearchFormField=" + this.egdsSearchFormField + ")";
    }
}
