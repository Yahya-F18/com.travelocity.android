package od3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTypeaheadList.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0015"}, m122960d2 = {"Lod3/g;", "Lod3/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "b", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: od3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTypeaheadNestedListItem implements InterfaceC57374c {

    /* renamed from: c */
    public static final int f228005c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtext;

    public EGDSTypeaheadNestedListItem(@NotNull String text, @NotNull String subtext) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        this.text = text;
        this.subtext = subtext;
    }

    @Override // od3.InterfaceC57374c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTypeaheadNestedListItem)) {
            return false;
        }
        EGDSTypeaheadNestedListItem eGDSTypeaheadNestedListItem = (EGDSTypeaheadNestedListItem) other;
        return Intrinsics.m123810e(this.text, eGDSTypeaheadNestedListItem.text) && Intrinsics.m123810e(this.subtext, eGDSTypeaheadNestedListItem.subtext);
    }

    @Override // od3.InterfaceC57374c
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + this.subtext.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTypeaheadNestedListItem(text=" + this.text + ", subtext=" + this.subtext + ")";
    }
}
