package tj0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.InterfaceC72669x;

/* compiled from: RumEvents.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\"\b\u0002\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\tHÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u0019\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R<\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00070\u00078\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ltj0/f0;", "Ltj0/o;", "", "viewId", "viewName", "", "primaryComponents", "", "Ltj0/x$a;", "", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;)V", "Ltj0/k;", "validate", "()Ltj0/k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "g", "Ljava/util/Map;", "getAttributes", "()Ljava/util/Map;", "setAttributes", "(Ljava/util/Map;)V", "metrics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tj0.f0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ViewInit extends AbstractC72660o {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String viewName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> primaryComponents;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes;

    public /* synthetic */ ViewInit(String str, String str2, List list, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, (i14 & 8) != 0 ? C41077t.m123590j() : map);
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getViewId() {
        return this.viewId;
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m228888c() {
        return this.primaryComponents;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getViewName() {
        return this.viewName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewInit)) {
            return false;
        }
        ViewInit viewInit = (ViewInit) other;
        return Intrinsics.m123810e(this.viewId, viewInit.viewId) && Intrinsics.m123810e(this.viewName, viewInit.viewName) && Intrinsics.m123810e(this.primaryComponents, viewInit.primaryComponents) && Intrinsics.m123810e(this.attributes, viewInit.attributes);
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public Map<InterfaceC72669x.a, Map<String, Object>> getAttributes() {
        return this.attributes;
    }

    public int hashCode() {
        return (((((this.viewId.hashCode() * 31) + this.viewName.hashCode()) * 31) + this.primaryComponents.hashCode()) * 31) + this.attributes.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewInit(viewId=" + this.viewId + ", viewName=" + this.viewName + ", primaryComponents=" + this.primaryComponents + ", attributes=" + this.attributes + ")";
    }

    @Override // tj0.AbstractC72660o, tj0.InterfaceC72669x
    @NotNull
    public C72655k validate() {
        C72655k c72655kM228922l = C72671z.m228922l(this.viewName);
        return !c72655kM228922l.getIsValid() ? c72655kM228922l : super.validate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewInit(@NotNull String viewId, @NotNull String viewName, @NotNull List<String> primaryComponents, @NotNull Map<InterfaceC72669x.a, ? extends Map<String, ? extends Object>> attributes) {
        super(viewId, attributes);
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(primaryComponents, "primaryComponents");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.viewId = viewId;
        this.viewName = viewName;
        this.primaryComponents = primaryComponents;
        this.attributes = attributes;
    }
}
