package bq1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoadingModels.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lbq1/b;", "", "Lbq1/c;", "lob", "Lbq1/d;", "theme", "", "contentDescription", "<init>", "(Lbq1/c;Lbq1/d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbq1/c;", "b", "()Lbq1/c;", "Lbq1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lbq1/d;", "Ljava/lang/String;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bq1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class EGDSLocalPackagesIconSpotlightAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6857c lob;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC6858d theme;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentDescription;

    public EGDSLocalPackagesIconSpotlightAttributes(@NotNull EnumC6857c lob, @NotNull EnumC6858d theme, @NotNull String contentDescription) {
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        this.lob = lob;
        this.theme = theme;
        this.contentDescription = contentDescription;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC6857c getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC6858d getTheme() {
        return this.theme;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSLocalPackagesIconSpotlightAttributes)) {
            return false;
        }
        EGDSLocalPackagesIconSpotlightAttributes eGDSLocalPackagesIconSpotlightAttributes = (EGDSLocalPackagesIconSpotlightAttributes) other;
        return this.lob == eGDSLocalPackagesIconSpotlightAttributes.lob && this.theme == eGDSLocalPackagesIconSpotlightAttributes.theme && Intrinsics.m123810e(this.contentDescription, eGDSLocalPackagesIconSpotlightAttributes.contentDescription);
    }

    public int hashCode() {
        return (((this.lob.hashCode() * 31) + this.theme.hashCode()) * 31) + this.contentDescription.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSLocalPackagesIconSpotlightAttributes(lob=" + this.lob + ", theme=" + this.theme + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ EGDSLocalPackagesIconSpotlightAttributes(EnumC6857c enumC6857c, EnumC6858d enumC6858d, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC6857c, enumC6858d, (i14 & 4) != 0 ? "" : str);
    }
}
