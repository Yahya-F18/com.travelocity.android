package cp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegalTextState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0013\b\u0081\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\f\u0010\rJ\\\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u001d\u0010\u0011¨\u0006%"}, m122960d2 = {"Lcp2/h;", "", "", "showLegalTextPopover", "showLegalTextBottomSheet", "", "legalTextStatic", "legalTextToolTip", "Lke/l;", "openAnalytics", "closeAnalytics", "closeAccessibility", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Lke/l;Lke/l;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLjava/lang/String;Ljava/lang/String;Lke/l;Lke/l;Ljava/lang/String;)Lcp2/h;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "i", "()Z", "b", "h", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "e", "d", PhoneLaunchActivity.TAG, "Lke/l;", "g", "()Lke/l;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cp2.h, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class LegalTextState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showLegalTextPopover;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showLegalTextBottomSheet;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String legalTextStatic;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String legalTextToolTip;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics openAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics closeAnalytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String closeAccessibility;

    public LegalTextState() {
        this(false, false, null, null, null, null, null, 127, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LegalTextState m59385b(LegalTextState legalTextState, boolean z14, boolean z15, String str, String str2, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = legalTextState.showLegalTextPopover;
        }
        if ((i14 & 2) != 0) {
            z15 = legalTextState.showLegalTextBottomSheet;
        }
        if ((i14 & 4) != 0) {
            str = legalTextState.legalTextStatic;
        }
        if ((i14 & 8) != 0) {
            str2 = legalTextState.legalTextToolTip;
        }
        if ((i14 & 16) != 0) {
            clientSideAnalytics = legalTextState.openAnalytics;
        }
        if ((i14 & 32) != 0) {
            clientSideAnalytics2 = legalTextState.closeAnalytics;
        }
        if ((i14 & 64) != 0) {
            str3 = legalTextState.closeAccessibility;
        }
        ClientSideAnalytics clientSideAnalytics3 = clientSideAnalytics2;
        String str4 = str3;
        ClientSideAnalytics clientSideAnalytics4 = clientSideAnalytics;
        String str5 = str;
        return legalTextState.m59386a(z14, z15, str5, str2, clientSideAnalytics4, clientSideAnalytics3, str4);
    }

    @NotNull
    /* renamed from: a */
    public final LegalTextState m59386a(boolean showLegalTextPopover, boolean showLegalTextBottomSheet, @NotNull String legalTextStatic, @NotNull String legalTextToolTip, ClientSideAnalytics openAnalytics, ClientSideAnalytics closeAnalytics, String closeAccessibility) {
        Intrinsics.checkNotNullParameter(legalTextStatic, "legalTextStatic");
        Intrinsics.checkNotNullParameter(legalTextToolTip, "legalTextToolTip");
        return new LegalTextState(showLegalTextPopover, showLegalTextBottomSheet, legalTextStatic, legalTextToolTip, openAnalytics, closeAnalytics, closeAccessibility);
    }

    /* renamed from: c, reason: from getter */
    public final String getCloseAccessibility() {
        return this.closeAccessibility;
    }

    /* renamed from: d, reason: from getter */
    public final ClientSideAnalytics getCloseAnalytics() {
        return this.closeAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLegalTextStatic() {
        return this.legalTextStatic;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegalTextState)) {
            return false;
        }
        LegalTextState legalTextState = (LegalTextState) other;
        return this.showLegalTextPopover == legalTextState.showLegalTextPopover && this.showLegalTextBottomSheet == legalTextState.showLegalTextBottomSheet && Intrinsics.m123810e(this.legalTextStatic, legalTextState.legalTextStatic) && Intrinsics.m123810e(this.legalTextToolTip, legalTextState.legalTextToolTip) && Intrinsics.m123810e(this.openAnalytics, legalTextState.openAnalytics) && Intrinsics.m123810e(this.closeAnalytics, legalTextState.closeAnalytics) && Intrinsics.m123810e(this.closeAccessibility, legalTextState.closeAccessibility);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getLegalTextToolTip() {
        return this.legalTextToolTip;
    }

    /* renamed from: g, reason: from getter */
    public final ClientSideAnalytics getOpenAnalytics() {
        return this.openAnalytics;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getShowLegalTextBottomSheet() {
        return this.showLegalTextBottomSheet;
    }

    public int hashCode() {
        int iHashCode = ((((((Boolean.hashCode(this.showLegalTextPopover) * 31) + Boolean.hashCode(this.showLegalTextBottomSheet)) * 31) + this.legalTextStatic.hashCode()) * 31) + this.legalTextToolTip.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.openAnalytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.closeAnalytics;
        int iHashCode3 = (iHashCode2 + (clientSideAnalytics2 == null ? 0 : clientSideAnalytics2.hashCode())) * 31;
        String str = this.closeAccessibility;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final boolean getShowLegalTextPopover() {
        return this.showLegalTextPopover;
    }

    @NotNull
    public String toString() {
        return "LegalTextState(showLegalTextPopover=" + this.showLegalTextPopover + ", showLegalTextBottomSheet=" + this.showLegalTextBottomSheet + ", legalTextStatic=" + this.legalTextStatic + ", legalTextToolTip=" + this.legalTextToolTip + ", openAnalytics=" + this.openAnalytics + ", closeAnalytics=" + this.closeAnalytics + ", closeAccessibility=" + this.closeAccessibility + ")";
    }

    public LegalTextState(boolean z14, boolean z15, @NotNull String legalTextStatic, @NotNull String legalTextToolTip, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, String str) {
        Intrinsics.checkNotNullParameter(legalTextStatic, "legalTextStatic");
        Intrinsics.checkNotNullParameter(legalTextToolTip, "legalTextToolTip");
        this.showLegalTextPopover = z14;
        this.showLegalTextBottomSheet = z15;
        this.legalTextStatic = legalTextStatic;
        this.legalTextToolTip = legalTextToolTip;
        this.openAnalytics = clientSideAnalytics;
        this.closeAnalytics = clientSideAnalytics2;
        this.closeAccessibility = str;
    }

    public /* synthetic */ LegalTextState(boolean z14, boolean z15, String str, String str2, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? "" : str, (i14 & 8) != 0 ? "" : str2, (i14 & 16) != 0 ? null : clientSideAnalytics, (i14 & 32) != 0 ? null : clientSideAnalytics2, (i14 & 64) != 0 ? null : str3);
    }
}
