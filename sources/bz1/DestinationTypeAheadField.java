package bz1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.qr0;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lbz1/a;", "", "Ln10/e0;", "typeAheadFieldData", "", "placeHolder", "Lmd0/qr0;", "renderType", "", "readOnly", "Lbz1/b;", "leftIcon", "<init>", "(Ln10/e0;Ljava/lang/String;Lmd0/qr0;ZLbz1/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/e0;", "getTypeAheadFieldData", "()Ln10/e0;", "b", "Ljava/lang/String;", "getPlaceHolder", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/qr0;", "getRenderType", "()Lmd0/qr0;", "d", "Z", "getReadOnly", "()Z", "e", "Lbz1/b;", "getLeftIcon", "()Lbz1/b;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationTypeAheadField {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfoFragment typeAheadFieldData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeHolder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final qr0 renderType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon leftIcon;

    public DestinationTypeAheadField(@NotNull TypeaheadInfoFragment typeAheadFieldData, @NotNull String placeHolder, @NotNull qr0 renderType, boolean z14, @NotNull Icon leftIcon) {
        Intrinsics.checkNotNullParameter(typeAheadFieldData, "typeAheadFieldData");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(leftIcon, "leftIcon");
        this.typeAheadFieldData = typeAheadFieldData;
        this.placeHolder = placeHolder;
        this.renderType = renderType;
        this.readOnly = z14;
        this.leftIcon = leftIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationTypeAheadField)) {
            return false;
        }
        DestinationTypeAheadField destinationTypeAheadField = (DestinationTypeAheadField) other;
        return Intrinsics.m123810e(this.typeAheadFieldData, destinationTypeAheadField.typeAheadFieldData) && Intrinsics.m123810e(this.placeHolder, destinationTypeAheadField.placeHolder) && this.renderType == destinationTypeAheadField.renderType && this.readOnly == destinationTypeAheadField.readOnly && Intrinsics.m123810e(this.leftIcon, destinationTypeAheadField.leftIcon);
    }

    public int hashCode() {
        return (((((((this.typeAheadFieldData.hashCode() * 31) + this.placeHolder.hashCode()) * 31) + this.renderType.hashCode()) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.leftIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "DestinationTypeAheadField(typeAheadFieldData=" + this.typeAheadFieldData + ", placeHolder=" + this.placeHolder + ", renderType=" + this.renderType + ", readOnly=" + this.readOnly + ", leftIcon=" + this.leftIcon + ")";
    }
}
