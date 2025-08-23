package hq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingResetFormParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\b\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\t\u0010\u001fR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010\u001f¨\u0006#"}, m122960d2 = {"Lhq2/j;", "", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "", "isSupportFallbackDateLess", "isSupportFallbackMultiRooms", "useProductList", "<init>", "(Lmd0/w23;Ljava/util/List;ZZZ)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/w23;", "getPropertySearchCriteriaInput", "()Lmd0/w23;", "b", "Ljava/util/List;", "getFeatures", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "e", "getUseProductList", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hq2.j, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LodgingResetFormParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PropertySearchCriteriaInput propertySearchCriteriaInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> features;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isSupportFallbackDateLess;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isSupportFallbackMultiRooms;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean useProductList;

    public LodgingResetFormParams() {
        this(null, null, false, false, false, 31, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingResetFormParams)) {
            return false;
        }
        LodgingResetFormParams lodgingResetFormParams = (LodgingResetFormParams) other;
        return Intrinsics.m123810e(this.propertySearchCriteriaInput, lodgingResetFormParams.propertySearchCriteriaInput) && Intrinsics.m123810e(this.features, lodgingResetFormParams.features) && this.isSupportFallbackDateLess == lodgingResetFormParams.isSupportFallbackDateLess && this.isSupportFallbackMultiRooms == lodgingResetFormParams.isSupportFallbackMultiRooms && this.useProductList == lodgingResetFormParams.useProductList;
    }

    public int hashCode() {
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        return ((((((((propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode()) * 31) + this.features.hashCode()) * 31) + Boolean.hashCode(this.isSupportFallbackDateLess)) * 31) + Boolean.hashCode(this.isSupportFallbackMultiRooms)) * 31) + Boolean.hashCode(this.useProductList);
    }

    @NotNull
    public String toString() {
        return "LodgingResetFormParams(propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", features=" + this.features + ", isSupportFallbackDateLess=" + this.isSupportFallbackDateLess + ", isSupportFallbackMultiRooms=" + this.isSupportFallbackMultiRooms + ", useProductList=" + this.useProductList + ")";
    }

    public LodgingResetFormParams(PropertySearchCriteriaInput propertySearchCriteriaInput, @NotNull List<String> features, boolean z14, boolean z15, boolean z16) {
        Intrinsics.checkNotNullParameter(features, "features");
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.features = features;
        this.isSupportFallbackDateLess = z14;
        this.isSupportFallbackMultiRooms = z15;
        this.useProductList = z16;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ LodgingResetFormParams(md0.PropertySearchCriteriaInput r2, java.util.List r3, boolean r4, boolean r5, boolean r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto L5
            r2 = 0
        L5:
            r8 = r7 & 2
            if (r8 == 0) goto Ld
            java.util.List r3 = kotlin.collections.C41063f.m123527n()
        Ld:
            r8 = r7 & 4
            r0 = 0
            if (r8 == 0) goto L13
            r4 = r0
        L13:
            r8 = r7 & 8
            if (r8 == 0) goto L18
            r5 = 1
        L18:
            r7 = r7 & 16
            if (r7 == 0) goto L23
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L29
        L23:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L29:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hq2.LodgingResetFormParams.<init>(md0.w23, java.util.List, boolean, boolean, boolean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
