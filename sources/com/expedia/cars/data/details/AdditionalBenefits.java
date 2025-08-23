package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/cars/data/details/AdditionalBenefits;", "", "headingText", "", "benefits", "", "Lcom/expedia/cars/data/details/BenefitItem;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getHeadingText", "()Ljava/lang/String;", "getBenefits", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class AdditionalBenefits {
    public static final int $stable = 8;

    @NotNull
    private final List<BenefitItem> benefits;

    @NotNull
    private final String headingText;

    public AdditionalBenefits(@NotNull String headingText, @NotNull List<BenefitItem> benefits) {
        Intrinsics.checkNotNullParameter(headingText, "headingText");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        this.headingText = headingText;
        this.benefits = benefits;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdditionalBenefits copy$default(AdditionalBenefits additionalBenefits, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = additionalBenefits.headingText;
        }
        if ((i14 & 2) != 0) {
            list = additionalBenefits.benefits;
        }
        return additionalBenefits.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeadingText() {
        return this.headingText;
    }

    @NotNull
    public final List<BenefitItem> component2() {
        return this.benefits;
    }

    @NotNull
    public final AdditionalBenefits copy(@NotNull String headingText, @NotNull List<BenefitItem> benefits) {
        Intrinsics.checkNotNullParameter(headingText, "headingText");
        Intrinsics.checkNotNullParameter(benefits, "benefits");
        return new AdditionalBenefits(headingText, benefits);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdditionalBenefits)) {
            return false;
        }
        AdditionalBenefits additionalBenefits = (AdditionalBenefits) other;
        return Intrinsics.m123810e(this.headingText, additionalBenefits.headingText) && Intrinsics.m123810e(this.benefits, additionalBenefits.benefits);
    }

    @NotNull
    public final List<BenefitItem> getBenefits() {
        return this.benefits;
    }

    @NotNull
    public final String getHeadingText() {
        return this.headingText;
    }

    public int hashCode() {
        return (this.headingText.hashCode() * 31) + this.benefits.hashCode();
    }

    @NotNull
    public String toString() {
        return "AdditionalBenefits(headingText=" + this.headingText + ", benefits=" + this.benefits + ")";
    }
}
