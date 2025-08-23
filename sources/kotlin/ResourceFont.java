package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Font.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR \u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R&\u0010\u000b\u001a\u00020\n8WX\u0097\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0019\u0012\u0004\b#\u0010$\u001a\u0004\b\"\u0010\u0014\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006%"}, m122960d2 = {"Lc2/p0;", "Lc2/m;", "", "resId", "Lc2/d0;", TextElement.JSON_PROPERTY_WEIGHT, "Lc2/y;", "style", "Lc2/c0;", "variationSettings", "Lc2/w;", "loadingStrategy", "<init>", "(ILc2/d0;ILc2/c0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "b", "I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lc2/d0;", "()Lc2/d0;", "e", "Lc2/c0;", "()Lc2/c0;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getLoadingStrategy-PKNRLFQ$annotations", "()V", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.p0, reason: from toString */
/* loaded from: classes.dex */
public final class ResourceFont implements InterfaceC7400m {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int resId;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final FontWeight weight;

    /* renamed from: d, reason: from kotlin metadata */
    public final int style;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C7381c0 variationSettings;

    /* renamed from: f, reason: from kotlin metadata */
    public final int loadingStrategy;

    public /* synthetic */ ResourceFont(int i14, FontWeight fontWeight, int i15, C7381c0 c7381c0, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, fontWeight, i15, c7381c0, i16);
    }

    @Override // kotlin.InterfaceC7400m
    /* renamed from: a, reason: from getter */
    public int getLoadingStrategy() {
        return this.loadingStrategy;
    }

    @Override // kotlin.InterfaceC7400m
    @NotNull
    /* renamed from: b, reason: from getter */
    public FontWeight getWeight() {
        return this.weight;
    }

    @Override // kotlin.InterfaceC7400m
    /* renamed from: c, reason: from getter */
    public int getStyle() {
        return this.style;
    }

    /* renamed from: d, reason: from getter */
    public final int getResId() {
        return this.resId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final C7381c0 getVariationSettings() {
        return this.variationSettings;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceFont)) {
            return false;
        }
        ResourceFont resourceFont = (ResourceFont) other;
        return this.resId == resourceFont.resId && Intrinsics.m123810e(getWeight(), resourceFont.getWeight()) && C7423y.m31189f(getStyle(), resourceFont.getStyle()) && Intrinsics.m123810e(this.variationSettings, resourceFont.variationSettings) && C7420w.m31176e(getLoadingStrategy(), resourceFont.getLoadingStrategy());
    }

    public int hashCode() {
        return (((((((this.resId * 31) + getWeight().getWeight()) * 31) + C7423y.m31190g(getStyle())) * 31) + C7420w.m31177f(getLoadingStrategy())) * 31) + this.variationSettings.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceFont(resId=" + this.resId + ", weight=" + getWeight() + ", style=" + ((Object) C7423y.m31191h(getStyle())) + ", loadingStrategy=" + ((Object) C7420w.m31178g(getLoadingStrategy())) + ')';
    }

    public ResourceFont(int i14, FontWeight fontWeight, int i15, C7381c0 c7381c0, int i16) {
        this.resId = i14;
        this.weight = fontWeight;
        this.style = i15;
        this.variationSettings = c7381c0;
        this.loadingStrategy = i16;
    }
}
