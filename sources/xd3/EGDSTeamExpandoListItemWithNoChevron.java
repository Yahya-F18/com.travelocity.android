package xd3;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamExpandoListItemWithNoChevron.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\"\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001b\u001a\u0004\b\u001d\u0010\u001c\"\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lxd3/a;", "", "Lkotlin/Function0;", "", "expandoTitle", "expandoContent", "", "expanded", "Lkotlin/Function1;", "onClick", "expandoTitleAccessibilityEnabled", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function2;", "b", "Z", "()Z", "d", "Lkotlin/jvm/functions/Function1;", "e", "()Lkotlin/jvm/functions/Function1;", "setExpandoTitleAccessibilityEnabled", "(Z)V", "flights-shopping_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xd3.a, reason: from toString */
/* loaded from: classes8.dex */
public final /* data */ class EGDSTeamExpandoListItemWithNoChevron {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> expandoTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> expandoContent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean expanded;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Boolean, Unit> onClick;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean expandoTitleAccessibilityEnabled;

    /* JADX WARN: Multi-variable type inference failed */
    public EGDSTeamExpandoListItemWithNoChevron(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> expandoTitle, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> expandoContent, boolean z14, @NotNull Function1<? super Boolean, Unit> onClick, boolean z15) {
        Intrinsics.checkNotNullParameter(expandoTitle, "expandoTitle");
        Intrinsics.checkNotNullParameter(expandoContent, "expandoContent");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.expandoTitle = expandoTitle;
        this.expandoContent = expandoContent;
        this.expanded = z14;
        this.onClick = onClick;
        this.expandoTitleAccessibilityEnabled = z15;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getExpanded() {
        return this.expanded;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m260511b() {
        return this.expandoContent;
    }

    @NotNull
    /* renamed from: c */
    public final Function2<InterfaceC3048a, Integer, Unit> m260512c() {
        return this.expandoTitle;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getExpandoTitleAccessibilityEnabled() {
        return this.expandoTitleAccessibilityEnabled;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<Boolean, Unit> m260514e() {
        return this.onClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamExpandoListItemWithNoChevron)) {
            return false;
        }
        EGDSTeamExpandoListItemWithNoChevron eGDSTeamExpandoListItemWithNoChevron = (EGDSTeamExpandoListItemWithNoChevron) other;
        return Intrinsics.m123810e(this.expandoTitle, eGDSTeamExpandoListItemWithNoChevron.expandoTitle) && Intrinsics.m123810e(this.expandoContent, eGDSTeamExpandoListItemWithNoChevron.expandoContent) && this.expanded == eGDSTeamExpandoListItemWithNoChevron.expanded && Intrinsics.m123810e(this.onClick, eGDSTeamExpandoListItemWithNoChevron.onClick) && this.expandoTitleAccessibilityEnabled == eGDSTeamExpandoListItemWithNoChevron.expandoTitleAccessibilityEnabled;
    }

    public int hashCode() {
        return (((((((this.expandoTitle.hashCode() * 31) + this.expandoContent.hashCode()) * 31) + Boolean.hashCode(this.expanded)) * 31) + this.onClick.hashCode()) * 31) + Boolean.hashCode(this.expandoTitleAccessibilityEnabled);
    }

    @NotNull
    public String toString() {
        return "EGDSTeamExpandoListItemWithNoChevron(expandoTitle=" + this.expandoTitle + ", expandoContent=" + this.expandoContent + ", expanded=" + this.expanded + ", onClick=" + this.onClick + ", expandoTitleAccessibilityEnabled=" + this.expandoTitleAccessibilityEnabled + ")";
    }
}
