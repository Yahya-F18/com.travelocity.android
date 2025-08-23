package jd3;

import ab3.C0436g;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b\u001b\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Ljd3/u;", "", "Ljd3/f;", C20314k.a.f69536h, "Ljd3/q;", "footerSource", "Lab3/g;", "sortHelper", "Ljd3/s;", "nestedSource", "Ljd3/e;", "stickyTableMetaData", "<init>", "(Ljd3/f;Ljd3/q;Lab3/g;Ljd3/s;Ljd3/e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/f;", "()Ljd3/f;", "b", "Ljd3/e;", "e", "()Ljd3/e;", "Ljd3/q;", "()Ljd3/q;", "Lab3/g;", "d", "()Lab3/g;", "Ljd3/s;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljd3/s;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.u, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class TableDependencySource {

    /* renamed from: c */
    public static final int f140146c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableAttributes attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final C36522e stickyTableMetaData;

    public TableDependencySource(@NotNull EGDSTableAttributes attributes, C36534q c36534q, C0436g c0436g, C36536s c36536s, C36522e c36522e) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.attributes = attributes;
        this.stickyTableMetaData = c36522e;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSTableAttributes getAttributes() {
        return this.attributes;
    }

    /* renamed from: b */
    public final C36534q m109169b() {
        return null;
    }

    /* renamed from: c */
    public final C36536s m109170c() {
        return null;
    }

    /* renamed from: d */
    public final C0436g m109171d() {
        return null;
    }

    /* renamed from: e, reason: from getter */
    public final C36522e getStickyTableMetaData() {
        return this.stickyTableMetaData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TableDependencySource)) {
            return false;
        }
        TableDependencySource tableDependencySource = (TableDependencySource) other;
        return Intrinsics.m123810e(this.attributes, tableDependencySource.attributes) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.stickyTableMetaData, tableDependencySource.stickyTableMetaData);
    }

    public int hashCode() {
        int iHashCode = this.attributes.hashCode() * 923521;
        C36522e c36522e = this.stickyTableMetaData;
        return iHashCode + (c36522e == null ? 0 : c36522e.hashCode());
    }

    @NotNull
    public String toString() {
        return "TableDependencySource(attributes=" + this.attributes + ", footerSource=" + ((Object) null) + ", sortHelper=" + ((Object) null) + ", nestedSource=" + ((Object) null) + ", stickyTableMetaData=" + this.stickyTableMetaData + ")";
    }

    public /* synthetic */ TableDependencySource(EGDSTableAttributes eGDSTableAttributes, C36534q c36534q, C0436g c0436g, C36536s c36536s, C36522e c36522e, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(eGDSTableAttributes, (i14 & 2) != 0 ? null : c36534q, (i14 & 4) != 0 ? null : c0436g, (i14 & 8) != 0 ? null : c36536s, (i14 & 16) != 0 ? null : c36522e);
    }
}
