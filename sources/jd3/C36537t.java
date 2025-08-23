package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd3.EGDSTableAttributes;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p689w1.EnumC78664a;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000f\"\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ljd3/t;", "", "", "sortableCell", "Ln0/i1;", "Lw1/a;", "headerToggleState", "showSortableIcon", "Ljd3/f$c;", "sortTypeForHeader", "<init>", "(ZLn0/i1;ZLjd3/f$c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Ln0/i1;", "getHeaderToggleState", "()Ln0/i1;", "d", "(Z)V", "Ljd3/f$c;", "()Ljd3/f$c;", "e", "(Ljd3/f$c;)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.t */
/* loaded from: classes7.dex */
public final class C36537t {

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean sortableCell;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<EnumC78664a> headerToggleState;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean showSortableIcon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public EGDSTableAttributes.c sortTypeForHeader;

    public C36537t(boolean z14, @NotNull InterfaceC53449i1<EnumC78664a> headerToggleState, boolean z15, @NotNull EGDSTableAttributes.c sortTypeForHeader) {
        Intrinsics.checkNotNullParameter(headerToggleState, "headerToggleState");
        Intrinsics.checkNotNullParameter(sortTypeForHeader, "sortTypeForHeader");
        this.sortableCell = z14;
        this.headerToggleState = headerToggleState;
        this.showSortableIcon = z15;
        this.sortTypeForHeader = sortTypeForHeader;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowSortableIcon() {
        return this.showSortableIcon;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSTableAttributes.c getSortTypeForHeader() {
        return this.sortTypeForHeader;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getSortableCell() {
        return this.sortableCell;
    }

    /* renamed from: d */
    public final void m109166d(boolean z14) {
        this.showSortableIcon = z14;
    }

    /* renamed from: e */
    public final void m109167e(@NotNull EGDSTableAttributes.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<set-?>");
        this.sortTypeForHeader = cVar;
    }

    public /* synthetic */ C36537t(boolean z14, InterfaceC53449i1 interfaceC53449i1, boolean z15, EGDSTableAttributes.c cVar, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, interfaceC53449i1, (i14 & 4) != 0 ? false : z15, (i14 & 8) != 0 ? EGDSTableAttributes.c.f140097d : cVar);
    }
}
