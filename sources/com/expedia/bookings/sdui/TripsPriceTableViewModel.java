package com.expedia.bookings.sdui;

import e43.InterfaceC23954f;
import e43.PriceTableLineText;
import e43.PriceTableSection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPriceTableViewModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\fR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\u000eR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010\u0010¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsPriceTableViewModel;", "Le43/f;", "", "header", "", "Le43/t0;", "sections", "Le43/i0;", "footer", "<init>", "(Ljava/lang/CharSequence;Ljava/util/List;Le43/i0;)V", "component1", "()Ljava/lang/CharSequence;", "component2", "()Ljava/util/List;", "component3", "()Le43/i0;", "copy", "(Ljava/lang/CharSequence;Ljava/util/List;Le43/i0;)Lcom/expedia/bookings/sdui/TripsPriceTableViewModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/CharSequence;", "getHeader", "Ljava/util/List;", "getSections", "Le43/i0;", "getFooter", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsPriceTableViewModel implements InterfaceC23954f {
    public static final int $stable = 8;
    private final PriceTableLineText footer;
    private final CharSequence header;

    @NotNull
    private final List<PriceTableSection> sections;

    public TripsPriceTableViewModel(CharSequence charSequence, @NotNull List<PriceTableSection> sections, PriceTableLineText priceTableLineText) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.header = charSequence;
        this.sections = sections;
        this.footer = priceTableLineText;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsPriceTableViewModel copy$default(TripsPriceTableViewModel tripsPriceTableViewModel, CharSequence charSequence, List list, PriceTableLineText priceTableLineText, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            charSequence = tripsPriceTableViewModel.header;
        }
        if ((i14 & 2) != 0) {
            list = tripsPriceTableViewModel.sections;
        }
        if ((i14 & 4) != 0) {
            priceTableLineText = tripsPriceTableViewModel.footer;
        }
        return tripsPriceTableViewModel.copy(charSequence, list, priceTableLineText);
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

    @NotNull
    public final TripsPriceTableViewModel copy(CharSequence header, @NotNull List<PriceTableSection> sections, PriceTableLineText footer) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new TripsPriceTableViewModel(header, sections, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPriceTableViewModel)) {
            return false;
        }
        TripsPriceTableViewModel tripsPriceTableViewModel = (TripsPriceTableViewModel) other;
        return Intrinsics.m123810e(this.header, tripsPriceTableViewModel.header) && Intrinsics.m123810e(this.sections, tripsPriceTableViewModel.sections) && Intrinsics.m123810e(this.footer, tripsPriceTableViewModel.footer);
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

    public int hashCode() {
        CharSequence charSequence = this.header;
        int iHashCode = (((charSequence == null ? 0 : charSequence.hashCode()) * 31) + this.sections.hashCode()) * 31;
        PriceTableLineText priceTableLineText = this.footer;
        return iHashCode + (priceTableLineText != null ? priceTableLineText.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        CharSequence charSequence = this.header;
        return "TripsPriceTableViewModel(header=" + ((Object) charSequence) + ", sections=" + this.sections + ", footer=" + this.footer + ")";
    }
}
