package kl0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Experience.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0001\u0012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\u0016R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\n\"\u0004\b\u0019\u0010\u0016R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, m122960d2 = {"Lkl0/c;", "", "", "pageName", "pageNameDetailed", "Lkl0/d;", "pageProductLine", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkl0/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getPageName", "setPageName", "(Ljava/lang/String;)V", "b", "getPageNameDetailed", "setPageNameDetailed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkl0/d;", "getPageProductLine", "()Lkl0/d;", "setPageProductLine", "(Lkl0/d;)V", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl0.c, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class Experience {

    /* renamed from: e */
    public static final int f158504e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_name")
    @NotNull
    public String pageName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_name_detailed")
    public String pageNameDetailed;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("page_product_line")
    public EnumC40751d pageProductLine;

    public Experience(@NotNull String pageName, String str, EnumC40751d enumC40751d) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        this.pageNameDetailed = str;
        this.pageProductLine = enumC40751d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Experience)) {
            return false;
        }
        Experience experience = (Experience) other;
        return Intrinsics.m123810e(this.pageName, experience.pageName) && Intrinsics.m123810e(this.pageNameDetailed, experience.pageNameDetailed) && this.pageProductLine == experience.pageProductLine;
    }

    public int hashCode() {
        int iHashCode = this.pageName.hashCode() * 31;
        String str = this.pageNameDetailed;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        EnumC40751d enumC40751d = this.pageProductLine;
        return iHashCode2 + (enumC40751d != null ? enumC40751d.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Experience(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ", pageProductLine=" + this.pageProductLine + ")";
    }
}
