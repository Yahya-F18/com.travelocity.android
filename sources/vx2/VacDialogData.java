package vx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0019\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lvx2/m0;", "", "", "paragraph", "", "Lge/c9;", "stylizedText", "Lmc3/c;", "buttonOrientation", "Lmc3/b;", "buttonAttributesList", "<init>", "(Ljava/lang/String;Ljava/util/List;Lmc3/c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lmc3/c;", "()Lmc3/c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.m0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VacDialogData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String paragraph;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<EgdsStylizedText> stylizedText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC46643c buttonOrientation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSDialogButtonAttributes> buttonAttributesList;

    public VacDialogData(String str, List<EgdsStylizedText> list, @NotNull EnumC46643c buttonOrientation, @NotNull List<EGDSDialogButtonAttributes> buttonAttributesList) {
        Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
        Intrinsics.checkNotNullParameter(buttonAttributesList, "buttonAttributesList");
        this.paragraph = str;
        this.stylizedText = list;
        this.buttonOrientation = buttonOrientation;
        this.buttonAttributesList = buttonAttributesList;
    }

    @NotNull
    /* renamed from: a */
    public final List<EGDSDialogButtonAttributes> m246515a() {
        return this.buttonAttributesList;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC46643c getButtonOrientation() {
        return this.buttonOrientation;
    }

    /* renamed from: c, reason: from getter */
    public final String getParagraph() {
        return this.paragraph;
    }

    /* renamed from: d */
    public final List<EgdsStylizedText> m246518d() {
        return this.stylizedText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacDialogData)) {
            return false;
        }
        VacDialogData vacDialogData = (VacDialogData) other;
        return Intrinsics.m123810e(this.paragraph, vacDialogData.paragraph) && Intrinsics.m123810e(this.stylizedText, vacDialogData.stylizedText) && this.buttonOrientation == vacDialogData.buttonOrientation && Intrinsics.m123810e(this.buttonAttributesList, vacDialogData.buttonAttributesList);
    }

    public int hashCode() {
        String str = this.paragraph;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<EgdsStylizedText> list = this.stylizedText;
        return ((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.buttonOrientation.hashCode()) * 31) + this.buttonAttributesList.hashCode();
    }

    @NotNull
    public String toString() {
        return "VacDialogData(paragraph=" + this.paragraph + ", stylizedText=" + this.stylizedText + ", buttonOrientation=" + this.buttonOrientation + ", buttonAttributesList=" + this.buttonAttributesList + ")";
    }

    public /* synthetic */ VacDialogData(String str, List list, EnumC46643c enumC46643c, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, enumC46643c, list2);
    }
}
