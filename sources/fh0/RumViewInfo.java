package fh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumViewChangedListener.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lfh0/k;", "", "Lfh0/h;", Element.JSON_PROPERTY_KEY, "", "", C20314k.a.f69536h, "", "isActive", "<init>", "(Lfh0/h;Ljava/util/Map;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lfh0/h;", "b", "()Lfh0/h;", "Ljava/util/Map;", "()Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: fh0.k, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RumViewInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final RumScopeKey key;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Map<String, Object> attributes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isActive;

    public RumViewInfo(@NotNull RumScopeKey key, @NotNull Map<String, ? extends Object> attributes, boolean z14) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.key = key;
        this.attributes = attributes;
        this.isActive = z14;
    }

    @NotNull
    /* renamed from: a */
    public final Map<String, Object> m80999a() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final RumScopeKey getKey() {
        return this.key;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsActive() {
        return this.isActive;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RumViewInfo)) {
            return false;
        }
        RumViewInfo rumViewInfo = (RumViewInfo) other;
        return Intrinsics.m123810e(this.key, rumViewInfo.key) && Intrinsics.m123810e(this.attributes, rumViewInfo.attributes) && this.isActive == rumViewInfo.isActive;
    }

    public int hashCode() {
        return (((this.key.hashCode() * 31) + this.attributes.hashCode()) * 31) + Boolean.hashCode(this.isActive);
    }

    @NotNull
    public String toString() {
        return "RumViewInfo(key=" + this.key + ", attributes=" + this.attributes + ", isActive=" + this.isActive + ")";
    }
}
