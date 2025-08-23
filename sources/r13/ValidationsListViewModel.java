package r13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.util.Map;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.Validations;
import org.jetbrains.annotations.NotNull;
import w13.AbstractC78679h;

/* compiled from: IdentityIncludedValidations.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0018\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR)\u0010\t\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lr13/b;", "", "", IconElement.JSON_PROPERTY_ICON, "Ln0/i1;", "title", "", "Lo03/ab;", "Lw13/h;", "validations", "<init>", "(Ljava/lang/String;Ln0/i1;Ln0/i1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getIcon", "b", "Ln0/i1;", "()Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r13.b, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ValidationsListViewModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String icon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<String> title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<Map<Validations, AbstractC78679h>> validations;

    public ValidationsListViewModel(@NotNull String icon, @NotNull InterfaceC53449i1<String> title, @NotNull InterfaceC53449i1<Map<Validations, AbstractC78679h>> validations) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.icon = icon;
        this.title = title;
        this.validations = validations;
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC53449i1<String> m197947a() {
        return this.title;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC53449i1<Map<Validations, AbstractC78679h>> m197948b() {
        return this.validations;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidationsListViewModel)) {
            return false;
        }
        ValidationsListViewModel validationsListViewModel = (ValidationsListViewModel) other;
        return Intrinsics.m123810e(this.icon, validationsListViewModel.icon) && Intrinsics.m123810e(this.title, validationsListViewModel.title) && Intrinsics.m123810e(this.validations, validationsListViewModel.validations);
    }

    public int hashCode() {
        return (((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.validations.hashCode();
    }

    @NotNull
    public String toString() {
        return "ValidationsListViewModel(icon=" + this.icon + ", title=" + this.title + ", validations=" + this.validations + ")";
    }
}
