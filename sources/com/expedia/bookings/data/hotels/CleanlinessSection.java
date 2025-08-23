package com.expedia.bookings.data.hotels;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CleanlinessAndSafetyPractices.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/CleanlinessSection;", "Lcom/expedia/bookings/data/hotels/ViewHolderData;", "Ljava/io/Serializable;", "<init>", "()V", "DataSection", "FooterSection", "Lcom/expedia/bookings/data/hotels/CleanlinessSection$DataSection;", "Lcom/expedia/bookings/data/hotels/CleanlinessSection$FooterSection;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class CleanlinessSection implements ViewHolderData, Serializable {

    /* compiled from: CleanlinessAndSafetyPractices.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/CleanlinessSection$DataSection;", "Lcom/expedia/bookings/data/hotels/CleanlinessSection;", "cleanlinessHeader", "Lcom/expedia/bookings/data/hotels/Header;", "safetyMeasures", "", "", "<init>", "(Lcom/expedia/bookings/data/hotels/Header;Ljava/util/List;)V", "getCleanlinessHeader", "()Lcom/expedia/bookings/data/hotels/Header;", "getSafetyMeasures", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DataSection extends CleanlinessSection {
        private final Header cleanlinessHeader;

        @NotNull
        private final List<String> safetyMeasures;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DataSection(Header header, @NotNull List<String> safetyMeasures) {
            super(null);
            Intrinsics.checkNotNullParameter(safetyMeasures, "safetyMeasures");
            this.cleanlinessHeader = header;
            this.safetyMeasures = safetyMeasures;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DataSection copy$default(DataSection dataSection, Header header, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                header = dataSection.cleanlinessHeader;
            }
            if ((i14 & 2) != 0) {
                list = dataSection.safetyMeasures;
            }
            return dataSection.copy(header, list);
        }

        /* renamed from: component1, reason: from getter */
        public final Header getCleanlinessHeader() {
            return this.cleanlinessHeader;
        }

        @NotNull
        public final List<String> component2() {
            return this.safetyMeasures;
        }

        @NotNull
        public final DataSection copy(Header cleanlinessHeader, @NotNull List<String> safetyMeasures) {
            Intrinsics.checkNotNullParameter(safetyMeasures, "safetyMeasures");
            return new DataSection(cleanlinessHeader, safetyMeasures);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DataSection)) {
                return false;
            }
            DataSection dataSection = (DataSection) other;
            return Intrinsics.m123810e(this.cleanlinessHeader, dataSection.cleanlinessHeader) && Intrinsics.m123810e(this.safetyMeasures, dataSection.safetyMeasures);
        }

        public final Header getCleanlinessHeader() {
            return this.cleanlinessHeader;
        }

        @NotNull
        public final List<String> getSafetyMeasures() {
            return this.safetyMeasures;
        }

        public int hashCode() {
            Header header = this.cleanlinessHeader;
            return ((header == null ? 0 : header.hashCode()) * 31) + this.safetyMeasures.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataSection(cleanlinessHeader=" + this.cleanlinessHeader + ", safetyMeasures=" + this.safetyMeasures + ")";
        }
    }

    /* compiled from: CleanlinessAndSafetyPractices.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/CleanlinessSection$FooterSection;", "Lcom/expedia/bookings/data/hotels/CleanlinessSection;", "footerLabel", "", "<init>", "(Ljava/lang/String;)V", "getFooterLabel", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class FooterSection extends CleanlinessSection {
        private final String footerLabel;

        public FooterSection(String str) {
            super(null);
            this.footerLabel = str;
        }

        public static /* synthetic */ FooterSection copy$default(FooterSection footerSection, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = footerSection.footerLabel;
            }
            return footerSection.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFooterLabel() {
            return this.footerLabel;
        }

        @NotNull
        public final FooterSection copy(String footerLabel) {
            return new FooterSection(footerLabel);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FooterSection) && Intrinsics.m123810e(this.footerLabel, ((FooterSection) other).footerLabel);
        }

        public final String getFooterLabel() {
            return this.footerLabel;
        }

        public int hashCode() {
            String str = this.footerLabel;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterSection(footerLabel=" + this.footerLabel + ")";
        }
    }

    public /* synthetic */ CleanlinessSection(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private CleanlinessSection() {
    }
}
