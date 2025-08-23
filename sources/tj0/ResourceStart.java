package tj0;

import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0010\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0004R\u0017\u0010\u0017\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR<\u0010&\u001a\u001c\u0012\u0004\u0012\u00020\u001f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\b0\u001e0\u001e8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Ltj0/r;", "Ltj0/o;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "viewId", "e", "resourceKey", "Landroid/net/Uri;", PhoneLaunchActivity.TAG, "Landroid/net/Uri;", "()Landroid/net/Uri;", "uri", "Ltj0/x$b;", "g", "Ltj0/x$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltj0/x$b;", "method", "", "Ltj0/x$a;", "h", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", C20314k.a.f69536h, "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.r, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ResourceStart extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String resourceKey;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Uri uri;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC72669x.b method;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final InterfaceC72669x.b getMethod() {
        return this.method;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getResourceKey() {
        return this.resourceKey;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceStart)) {
            return false;
        }
        ResourceStart resourceStart = (ResourceStart) other;
        return Intrinsics.m123810e(this.viewId, resourceStart.viewId) && Intrinsics.m123810e(this.resourceKey, resourceStart.resourceKey) && Intrinsics.m123810e(this.uri, resourceStart.uri) && this.method == resourceStart.method && Intrinsics.m123810e(this.attributes, resourceStart.attributes);
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        return (((((((this.viewId.hashCode() * 31) + this.resourceKey.hashCode()) * 31) + this.uri.hashCode()) * 31) + this.method.hashCode()) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResourceStart(viewId=" + this.viewId + ", resourceKey=" + this.resourceKey + ", uri=" + this.uri + ", method=" + this.method + ", attributes=" + this.attributes + ")";
    }
}
