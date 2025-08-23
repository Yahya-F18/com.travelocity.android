package wb3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tc3.EnumC72099c;

/* compiled from: EGDSBannerLink.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R*\u0010\n\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\t8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwb3/c;", "", "", "linkText", "Lkotlin/Function0;", "", "onClick", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Ltc3/c;", "role", "(Ljava/lang/String;Ltc3/c;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltc3/c;", "()Ltc3/c;", "setRole$core_travelocityRelease", "(Ltc3/c;)V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wb3.c, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSBannerLink {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onClick;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public EnumC72099c role;

    public EGDSBannerLink(@NotNull String linkText, @NotNull Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.linkText = linkText;
        this.onClick = onClick;
        this.role = EnumC72099c.f289051e;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m249510b() {
        return this.onClick;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC72099c getRole() {
        return this.role;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSBannerLink)) {
            return false;
        }
        EGDSBannerLink eGDSBannerLink = (EGDSBannerLink) other;
        return Intrinsics.m123810e(this.linkText, eGDSBannerLink.linkText) && Intrinsics.m123810e(this.onClick, eGDSBannerLink.onClick);
    }

    public int hashCode() {
        return (this.linkText.hashCode() * 31) + this.onClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSBannerLink(linkText=" + this.linkText + ", onClick=" + this.onClick + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSBannerLink(@NotNull String linkText, @NotNull EnumC72099c role, @NotNull Function0<Unit> onClick) {
        this(linkText, onClick);
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(role, "role");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.role = role;
    }
}
