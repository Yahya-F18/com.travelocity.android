package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RandomAccessOne.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ly12/u0;", "", "", "id", "", "childrenIds", "Ly12/l;", ModuleResponse.JSON_PROPERTY_ELEMENT, "<init>", "(Ljava/lang/String;Ljava/util/List;Ly12/l;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ly12/l;)Ly12/u0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Ly12/l;", "d", "()Ly12/l;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.u0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TemplateComponent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> childrenIds;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Element element;

    public TemplateComponent(@NotNull String id4, @NotNull List<String> childrenIds, @NotNull Element element) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(childrenIds, "childrenIds");
        Intrinsics.checkNotNullParameter(element, "element");
        this.id = id4;
        this.childrenIds = childrenIds;
        this.element = element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ TemplateComponent m266411b(TemplateComponent templateComponent, String str, List list, Element c84634l, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = templateComponent.id;
        }
        if ((i14 & 2) != 0) {
            list = templateComponent.childrenIds;
        }
        if ((i14 & 4) != 0) {
            c84634l = templateComponent.element;
        }
        return templateComponent.m266412a(str, list, c84634l);
    }

    @NotNull
    /* renamed from: a */
    public final TemplateComponent m266412a(@NotNull String id4, @NotNull List<String> childrenIds, @NotNull Element element) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(childrenIds, "childrenIds");
        Intrinsics.checkNotNullParameter(element, "element");
        return new TemplateComponent(id4, childrenIds, element);
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m266413c() {
        return this.childrenIds;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final Element getElement() {
        return this.element;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TemplateComponent)) {
            return false;
        }
        TemplateComponent templateComponent = (TemplateComponent) other;
        return Intrinsics.m123810e(this.id, templateComponent.id) && Intrinsics.m123810e(this.childrenIds, templateComponent.childrenIds) && Intrinsics.m123810e(this.element, templateComponent.element);
    }

    public int hashCode() {
        return (((this.id.hashCode() * 31) + this.childrenIds.hashCode()) * 31) + this.element.hashCode();
    }

    @NotNull
    public String toString() {
        return "TemplateComponent(id=" + this.id + ", childrenIds=" + this.childrenIds + ", element=" + this.element + ")";
    }
}
