package com.google.accompanist.flowlayout;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: Layout.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u001c\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\n\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0017\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, m122960d2 = {"Lcom/google/accompanist/flowlayout/d;", "", "", "mainAxisMin", "mainAxisMax", "crossAxisMin", "crossAxisMax", "<init>", "(IIII)V", "Ll2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/google/accompanist/flowlayout/b;", ListElement.JSON_PROPERTY_ORIENTATION, "(JLcom/google/accompanist/flowlayout/b;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "d", "getCrossAxisMax", "flowlayout_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.google.accompanist.flowlayout.d, reason: from toString */
/* loaded from: classes10.dex */
public final /* data */ class OrientationIndependentConstraints {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int mainAxisMin;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int mainAxisMax;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int crossAxisMin;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int crossAxisMax;

    public /* synthetic */ OrientationIndependentConstraints(long j14, EnumC18765b enumC18765b, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, enumC18765b);
    }

    /* renamed from: a, reason: from getter */
    public final int getCrossAxisMin() {
        return this.crossAxisMin;
    }

    /* renamed from: b, reason: from getter */
    public final int getMainAxisMax() {
        return this.mainAxisMax;
    }

    /* renamed from: c, reason: from getter */
    public final int getMainAxisMin() {
        return this.mainAxisMin;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrientationIndependentConstraints)) {
            return false;
        }
        OrientationIndependentConstraints orientationIndependentConstraints = (OrientationIndependentConstraints) other;
        return this.mainAxisMin == orientationIndependentConstraints.mainAxisMin && this.mainAxisMax == orientationIndependentConstraints.mainAxisMax && this.crossAxisMin == orientationIndependentConstraints.crossAxisMin && this.crossAxisMax == orientationIndependentConstraints.crossAxisMax;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.mainAxisMin) * 31) + Integer.hashCode(this.mainAxisMax)) * 31) + Integer.hashCode(this.crossAxisMin)) * 31) + Integer.hashCode(this.crossAxisMax);
    }

    @NotNull
    public String toString() {
        return "OrientationIndependentConstraints(mainAxisMin=" + this.mainAxisMin + ", mainAxisMax=" + this.mainAxisMax + ", crossAxisMin=" + this.crossAxisMin + ", crossAxisMax=" + this.crossAxisMax + ')';
    }

    public OrientationIndependentConstraints(int i14, int i15, int i16, int i17) {
        this.mainAxisMin = i14;
        this.mainAxisMax = i15;
        this.crossAxisMin = i16;
        this.crossAxisMax = i17;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public OrientationIndependentConstraints(long j14, EnumC18765b orientation) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        EnumC18765b enumC18765b = EnumC18765b.f61130d;
        this(orientation == enumC18765b ? C42753b.m134729n(j14) : C42753b.m134728m(j14), orientation == enumC18765b ? C42753b.m134727l(j14) : C42753b.m134726k(j14), orientation == enumC18765b ? C42753b.m134728m(j14) : C42753b.m134729n(j14), orientation == enumC18765b ? C42753b.m134726k(j14) : C42753b.m134727l(j14));
    }
}
