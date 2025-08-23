package jl2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceInsightItem.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, m122960d2 = {"Ljl2/p0;", "Ljava/io/Serializable;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Ljl2/p;", IconElement.JSON_PROPERTY_ICON, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljl2/p;Ljava/lang/String;)V", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/String;", "e", "Ljl2/p;", "b", "()Ljl2/p;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl2.p0 */
/* loaded from: classes2.dex */
public class C37102p0 implements Serializable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata */
    public final PriceInsightIcon icon;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String accessibility;

    public C37102p0(@NotNull String text, PriceInsightIcon priceInsightIcon, @NotNull String accessibility) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        this.text = text;
        this.icon = priceInsightIcon;
        this.accessibility = accessibility;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public PriceInsightIcon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public String getText() {
        return this.text;
    }
}
