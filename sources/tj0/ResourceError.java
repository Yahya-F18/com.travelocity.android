package tj0;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R<\u0010\u0019\u001a\u001c\u0012\u0004\u0012\u00020\u0012\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00110\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u000e\u001a\u0004\b\r\u0010\u0004R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u000e\u001a\u0004\b\u0013\u0010\u0004R\u0017\u0010\"\u001a\u00020\u001e8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!R\u0017\u0010(\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Ltj0/q;", "Ltj0/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "viewId", "", "Ltj0/x$a;", "e", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", C20314k.a.f69536h, PhoneLaunchActivity.TAG, Element.JSON_PROPERTY_KEY, "g", GrowthMobileProviderImpl.MESSAGE, "Ltj0/v;", "h", "Ltj0/v;", "()Ltj0/v;", "source", "", "i", "Ljava/lang/Throwable;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Throwable;", "error", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.q, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ResourceError extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String key;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC72667v source;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final Throwable error;

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceError)) {
            return false;
        }
        ResourceError resourceError = (ResourceError) other;
        return Intrinsics.m123810e(this.viewId, resourceError.viewId) && Intrinsics.m123810e(this.attributes, resourceError.attributes) && Intrinsics.m123810e(this.key, resourceError.key) && Intrinsics.m123810e(this.message, resourceError.message) && this.source == resourceError.source && Intrinsics.m123810e(this.error, resourceError.error);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EnumC72667v getSource() {
        return this.source;
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        return (((((((((this.viewId.hashCode() * 31) + this.attributes.hashCode()) * 31) + this.key.hashCode()) * 31) + this.message.hashCode()) * 31) + this.source.hashCode()) * 31) + this.error.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceError(viewId=" + this.viewId + ", attributes=" + this.attributes + ", key=" + this.key + ", message=" + this.message + ", source=" + this.source + ", error=" + this.error + ")";
    }
}
