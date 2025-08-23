package zc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zc3.AbstractC87105b;

/* compiled from: EGDSPillAttributes.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lzc3/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "", "leadingIconSrc", "Lzc3/b;", "type", "", "isEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Lzc3/b;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzc3/b;", "()Lzc3/b;", "d", "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSPillAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer leadingIconSrc;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC87105b type;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isEnabled;

    public EGDSPillAttributes(@NotNull String label, Integer num, @NotNull AbstractC87105b type, boolean z14) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(type, "type");
        this.label = label;
        this.leadingIconSrc = num;
        this.type = type;
        this.isEnabled = z14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getLeadingIconSrc() {
        return this.leadingIconSrc;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AbstractC87105b getType() {
        return this.type;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSPillAttributes)) {
            return false;
        }
        EGDSPillAttributes eGDSPillAttributes = (EGDSPillAttributes) other;
        return Intrinsics.m123810e(this.label, eGDSPillAttributes.label) && Intrinsics.m123810e(this.leadingIconSrc, eGDSPillAttributes.leadingIconSrc) && Intrinsics.m123810e(this.type, eGDSPillAttributes.type) && this.isEnabled == eGDSPillAttributes.isEnabled;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        Integer num = this.leadingIconSrc;
        return ((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.type.hashCode()) * 31) + Boolean.hashCode(this.isEnabled);
    }

    @NotNull
    public String toString() {
        return "EGDSPillAttributes(label=" + this.label + ", leadingIconSrc=" + this.leadingIconSrc + ", type=" + this.type + ", isEnabled=" + this.isEnabled + ")";
    }

    public /* synthetic */ EGDSPillAttributes(String str, Integer num, AbstractC87105b abstractC87105b, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? AbstractC87105b.b.f360155b : abstractC87105b, (i14 & 8) != 0 ? true : z14);
    }
}
