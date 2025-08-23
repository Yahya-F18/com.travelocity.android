package bz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.qr0;
import n10.TypeaheadInfoFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: TCEModels.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lbz1/c;", "", "Ln10/e0;", "typeAheadFieldData", "", "placeHolder", "inputValue", "sourceRegionId", "Lmd0/qr0;", "renderType", "", "readOnly", "Lbz1/b;", "leftIcon", "<init>", "(Ln10/e0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/qr0;ZLbz1/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln10/e0;", "getTypeAheadFieldData", "()Ln10/e0;", "b", "Ljava/lang/String;", "getPlaceHolder", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getInputValue", "d", "getSourceRegionId", "e", "Lmd0/qr0;", "getRenderType", "()Lmd0/qr0;", PhoneLaunchActivity.TAG, "Z", "getReadOnly", "()Z", "g", "Lbz1/b;", "getLeftIcon", "()Lbz1/b;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bz1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SourceTypeAheadField {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TypeaheadInfoFragment typeAheadFieldData;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placeHolder;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String inputValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String sourceRegionId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final qr0 renderType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean readOnly;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Icon leftIcon;

    public SourceTypeAheadField(@NotNull TypeaheadInfoFragment typeAheadFieldData, @NotNull String placeHolder, String str, String str2, @NotNull qr0 renderType, boolean z14, @NotNull Icon leftIcon) {
        Intrinsics.checkNotNullParameter(typeAheadFieldData, "typeAheadFieldData");
        Intrinsics.checkNotNullParameter(placeHolder, "placeHolder");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(leftIcon, "leftIcon");
        this.typeAheadFieldData = typeAheadFieldData;
        this.placeHolder = placeHolder;
        this.inputValue = str;
        this.sourceRegionId = str2;
        this.renderType = renderType;
        this.readOnly = z14;
        this.leftIcon = leftIcon;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SourceTypeAheadField)) {
            return false;
        }
        SourceTypeAheadField sourceTypeAheadField = (SourceTypeAheadField) other;
        return Intrinsics.m123810e(this.typeAheadFieldData, sourceTypeAheadField.typeAheadFieldData) && Intrinsics.m123810e(this.placeHolder, sourceTypeAheadField.placeHolder) && Intrinsics.m123810e(this.inputValue, sourceTypeAheadField.inputValue) && Intrinsics.m123810e(this.sourceRegionId, sourceTypeAheadField.sourceRegionId) && this.renderType == sourceTypeAheadField.renderType && this.readOnly == sourceTypeAheadField.readOnly && Intrinsics.m123810e(this.leftIcon, sourceTypeAheadField.leftIcon);
    }

    public int hashCode() {
        int iHashCode = ((this.typeAheadFieldData.hashCode() * 31) + this.placeHolder.hashCode()) * 31;
        String str = this.inputValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sourceRegionId;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.renderType.hashCode()) * 31) + Boolean.hashCode(this.readOnly)) * 31) + this.leftIcon.hashCode();
    }

    @NotNull
    public String toString() {
        return "SourceTypeAheadField(typeAheadFieldData=" + this.typeAheadFieldData + ", placeHolder=" + this.placeHolder + ", inputValue=" + this.inputValue + ", sourceRegionId=" + this.sourceRegionId + ", renderType=" + this.renderType + ", readOnly=" + this.readOnly + ", leftIcon=" + this.leftIcon + ")";
    }
}
