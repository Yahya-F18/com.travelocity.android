package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42773v;

/* compiled from: AutoSizeText.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0016\u0010\"¨\u0006#"}, m122960d2 = {"Lcq1/t;", "", "", "maxLines", "Ll2/h;", "acceptableError", "Ll2/v;", "maxFontSize", "minFontSize", "Lmd3/a;", "egdsTextStyle", "<init>", "(IFJJLmd3/a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "F", "getAcceptableError-D9Ej5fM", "()F", "J", "()J", "d", "e", "Lmd3/a;", "()Lmd3/a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cq1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ExtendedEGDSTextStyle {

    /* renamed from: f */
    public static final int f70439f = AbstractC52073a.f208120e;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int maxLines;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float acceptableError;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long maxFontSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long minFontSize;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC52073a egdsTextStyle;

    public /* synthetic */ ExtendedEGDSTextStyle(int i14, float f14, long j14, long j15, AbstractC52073a abstractC52073a, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, f14, j14, j15, abstractC52073a);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AbstractC52073a getEgdsTextStyle() {
        return this.egdsTextStyle;
    }

    /* renamed from: b, reason: from getter */
    public final long getMaxFontSize() {
        return this.maxFontSize;
    }

    /* renamed from: c, reason: from getter */
    public final int getMaxLines() {
        return this.maxLines;
    }

    /* renamed from: d, reason: from getter */
    public final long getMinFontSize() {
        return this.minFontSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtendedEGDSTextStyle)) {
            return false;
        }
        ExtendedEGDSTextStyle extendedEGDSTextStyle = (ExtendedEGDSTextStyle) other;
        return this.maxLines == extendedEGDSTextStyle.maxLines && C42759h.m134764r(this.acceptableError, extendedEGDSTextStyle.acceptableError) && C42773v.m134863e(this.maxFontSize, extendedEGDSTextStyle.maxFontSize) && C42773v.m134863e(this.minFontSize, extendedEGDSTextStyle.minFontSize) && Intrinsics.m123810e(this.egdsTextStyle, extendedEGDSTextStyle.egdsTextStyle);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.maxLines) * 31) + C42759h.m134765t(this.acceptableError)) * 31) + C42773v.m134867i(this.maxFontSize)) * 31) + C42773v.m134867i(this.minFontSize)) * 31) + this.egdsTextStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExtendedEGDSTextStyle(maxLines=" + this.maxLines + ", acceptableError=" + C42759h.m134766u(this.acceptableError) + ", maxFontSize=" + C42773v.m134868j(this.maxFontSize) + ", minFontSize=" + C42773v.m134868j(this.minFontSize) + ", egdsTextStyle=" + this.egdsTextStyle + ")";
    }

    public ExtendedEGDSTextStyle(int i14, float f14, long j14, long j15, AbstractC52073a egdsTextStyle) {
        Intrinsics.checkNotNullParameter(egdsTextStyle, "egdsTextStyle");
        this.maxLines = i14;
        this.acceptableError = f14;
        this.maxFontSize = j14;
        this.minFontSize = j15;
        this.egdsTextStyle = egdsTextStyle;
    }

    public /* synthetic */ ExtendedEGDSTextStyle(int i14, float f14, long j14, long j15, AbstractC52073a abstractC52073a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? Integer.MAX_VALUE : i14, (i15 & 2) != 0 ? C42759h.m134762p(5) : f14, (i15 & 4) != 0 ? C42773v.INSTANCE.m134870a() : j14, (i15 & 8) != 0 ? C42773v.INSTANCE.m134870a() : j15, (i15 & 16) != 0 ? new AbstractC52073a.b(null, null, 0, null, 15, null) : abstractC52073a, null);
    }
}
