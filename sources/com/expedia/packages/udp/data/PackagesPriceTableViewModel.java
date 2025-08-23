package com.expedia.packages.udp.data;

import e43.InterfaceC23954f;
import e43.PriceTableLineText;
import e43.PriceTableSection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesPriceTableViewModel.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014JD\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010&\u001a\u0004\b'\u0010\u0014¨\u0006("}, m122960d2 = {"Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "Le43/f;", "", "header", "", "Le43/t0;", "sections", "Le43/i0;", "footer", "", "totalPriceKlarna", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;Le43/i0;Ljava/lang/String;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()Ljava/util/List;", "component3", "()Le43/i0;", "component4", "()Ljava/lang/String;", "copy", "(Ljava/lang/CharSequence;Ljava/util/List;Le43/i0;Ljava/lang/String;)Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getHeader", "Ljava/util/List;", "getSections", "Le43/i0;", "getFooter", "Ljava/lang/String;", "getTotalPriceKlarna", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesPriceTableViewModel implements InterfaceC23954f {
    public static final int $stable = 8;
    private final PriceTableLineText footer;
    private final CharSequence header;

    @NotNull
    private final List<PriceTableSection> sections;
    private final String totalPriceKlarna;

    public PackagesPriceTableViewModel(CharSequence charSequence, @NotNull List<PriceTableSection> sections, PriceTableLineText priceTableLineText, String str) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.header = charSequence;
        this.sections = sections;
        this.footer = priceTableLineText;
        this.totalPriceKlarna = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackagesPriceTableViewModel copy$default(PackagesPriceTableViewModel packagesPriceTableViewModel, CharSequence charSequence, List list, PriceTableLineText priceTableLineText, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = packagesPriceTableViewModel.header;
        }
        if ((i14 & 2) != 0) {
            list = packagesPriceTableViewModel.sections;
        }
        if ((i14 & 4) != 0) {
            priceTableLineText = packagesPriceTableViewModel.footer;
        }
        if ((i14 & 8) != 0) {
            str = packagesPriceTableViewModel.totalPriceKlarna;
        }
        return packagesPriceTableViewModel.copy(charSequence, list, priceTableLineText, str);
    }

    /* renamed from: component1, reason: from getter */
    public final CharSequence getHeader() {
        return this.header;
    }

    @NotNull
    public final List<PriceTableSection> component2() {
        return this.sections;
    }

    /* renamed from: component3, reason: from getter */
    public final PriceTableLineText getFooter() {
        return this.footer;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTotalPriceKlarna() {
        return this.totalPriceKlarna;
    }

    @NotNull
    public final PackagesPriceTableViewModel copy(CharSequence header, @NotNull List<PriceTableSection> sections, PriceTableLineText footer, String totalPriceKlarna) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new PackagesPriceTableViewModel(header, sections, footer, totalPriceKlarna);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesPriceTableViewModel)) {
            return false;
        }
        PackagesPriceTableViewModel packagesPriceTableViewModel = (PackagesPriceTableViewModel) other;
        return Intrinsics.m123810e(this.header, packagesPriceTableViewModel.header) && Intrinsics.m123810e(this.sections, packagesPriceTableViewModel.sections) && Intrinsics.m123810e(this.footer, packagesPriceTableViewModel.footer) && Intrinsics.m123810e(this.totalPriceKlarna, packagesPriceTableViewModel.totalPriceKlarna);
    }

    @Override // e43.InterfaceC23954f
    public PriceTableLineText getFooter() {
        return this.footer;
    }

    @Override // e43.InterfaceC23954f
    public CharSequence getHeader() {
        return this.header;
    }

    @Override // e43.InterfaceC23954f
    @NotNull
    public List<PriceTableSection> getSections() {
        return this.sections;
    }

    public final String getTotalPriceKlarna() {
        return this.totalPriceKlarna;
    }

    public int hashCode() {
        CharSequence charSequence = this.header;
        int iHashCode = (((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.sections.hashCode()) * 31;
        PriceTableLineText priceTableLineText = this.footer;
        int iHashCode2 = (iHashCode + (priceTableLineText == null ? 0 : priceTableLineText.hashCode())) * 31;
        String str = this.totalPriceKlarna;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.header;
        return "PackagesPriceTableViewModel(header=" + ((Object) charSequence) + ", sections=" + this.sections + ", footer=" + this.footer + ", totalPriceKlarna=" + this.totalPriceKlarna + ")";
    }
}
